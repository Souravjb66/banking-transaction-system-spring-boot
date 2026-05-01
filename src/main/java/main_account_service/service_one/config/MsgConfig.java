package main_account_service.service_one.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MsgConfig {
//    private final SqsTemplate sqsTemplate;
    ////    private final String queueName = "my-transaction.fifo";
//    private final String queueUrl = "https://sqs.ap-south-1.amazonaws.com/226732809259/my-transaction.fifo";
//
//    public MsgProduce(SqsTemplate sqsTemplate) {
//        this.sqsTemplate = sqsTemplate;
//    }
//    public void sendMessage(String message) {
//        sqsTemplate.send(to -> to
//                .queue(queueUrl)
//                .payload(message)
//                .messageGroupId("group-1") // ✅ Required for FIFO queues
//        );
//        System.out.println("✅ Message sent to SQS FIFO queue: " + message);
//        System.out.println("✅ Message sent to SQS: " + message);
//    }
    public static final String EXCHANGE_NAME = "transaction-exchange";
    public static final String QUEUE_NAME = "my-queue";
    public static final String ROUTING_KEY = "transaction.created";


    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }
}