package az.bank.exception;

public class BadRequestException extends GenericError{
    public BadRequestException(ErrorCodes codes, Object...arguments) {
        super(codes.code, codes.code,400,arguments);
    }
}
