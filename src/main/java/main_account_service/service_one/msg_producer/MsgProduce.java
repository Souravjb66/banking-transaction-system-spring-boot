package main_account_service.service_one.msg_producer;
//import io.awspring.cloud.sqs.operations.SqsTemplate;
import main_account_service.service_one.config.MsgConfig;
import main_account_service.service_one.models.Transactions;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;


@Service
public class MsgProduce{

    private final RabbitTemplate rabbitTemplate;

    public MsgProduce(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage( byte[] message) {
        rabbitTemplate.convertAndSend(
                MsgConfig.EXCHANGE_NAME,
                MsgConfig.ROUTING_KEY,
                message
        );
        System.out.println("✅ Sent message to exchange [" + MsgConfig.EXCHANGE_NAME + "] with routing key [" + MsgConfig.ROUTING_KEY + "]: " + message);
    }

}

//@Configuration
//public class MsgConfig {
////    private final SqsTemplate sqsTemplate;
//////    private final String queueName = "my-transaction.fifo";
////    private final String queueUrl = "https://sqs.ap-south-1.amazonaws.com/226732809259/my-transaction.fifo";
////
////    public MsgProduce(SqsTemplate sqsTemplate) {
////        this.sqsTemplate = sqsTemplate;
////    }
////    public void sendMessage(String message) {
////        sqsTemplate.send(to -> to
////                .queue(queueUrl)
////                .payload(message)
////                .messageGroupId("group-1") // ✅ Required for FIFO queues
////        );
////        System.out.println("✅ Message sent to SQS FIFO queue: " + message);
////        System.out.println("✅ Message sent to SQS: " + message);
////    }
//public static final String EXCHANGE_NAME = "transaction-exchange";
//    public static final String QUEUE_NAME = "my-queue";
//    public static final String ROUTING_KEY = "transaction.created";
//
//    @Bean
//    public DirectExchange exchange() {
//        return new DirectExchange(EXCHANGE_NAME);
//    }
//
//    @Bean
//    public Queue queue() {
//        return new Queue(QUEUE_NAME, true);
//    }
//
//    @Bean
//    public Binding binding(Queue queue, DirectExchange exchange) {
//        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
//    }
//}
