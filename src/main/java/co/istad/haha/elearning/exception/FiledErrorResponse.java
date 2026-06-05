package co.istad.haha.elearning.exception;


public record FiledErrorResponse(
        String filed,
        String reason
) {
}