
package com.ws.gen;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ws.gen package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _GetMessageAuthor_QNAME = new QName("http://service.ejb.com/", "getMessageAuthor");
    private final static QName _GetProductByProductCode_QNAME = new QName("http://service.ejb.com/", "getProductByProductCode");
    private final static QName _PrintMessageResponse_QNAME = new QName("http://service.ejb.com/", "printMessageResponse");
    private final static QName _SendPersonMessage_QNAME = new QName("http://service.ejb.com/", "sendPersonMessage");
    private final static QName _UpdateAndDeleteProductResponse_QNAME = new QName("http://service.ejb.com/", "updateAndDeleteProductResponse");
    private final static QName _PrintMessage_QNAME = new QName("http://service.ejb.com/", "printMessage");
    private final static QName _AddNewProductResponse_QNAME = new QName("http://service.ejb.com/", "addNewProductResponse");
    private final static QName _GetProductByProductCodeResponse_QNAME = new QName("http://service.ejb.com/", "getProductByProductCodeResponse");
    private final static QName _SendPersonMessageResponse_QNAME = new QName("http://service.ejb.com/", "sendPersonMessageResponse");
    private final static QName _ProductModel_QNAME = new QName("http://service.ejb.com/", "productModel");
    private final static QName _AddNewProduct_QNAME = new QName("http://service.ejb.com/", "addNewProduct");
    private final static QName _UpdateAndDeleteProduct_QNAME = new QName("http://service.ejb.com/", "updateAndDeleteProduct");
    private final static QName _ResponseStatus_QNAME = new QName("http://service.ejb.com/", "responseStatus");
    private final static QName _GetMessageAuthorResponse_QNAME = new QName("http://service.ejb.com/", "getMessageAuthorResponse");
    private final static QName _AddProductResponse_QNAME = new QName("http://service.ejb.com/", "addProductResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ws.gen
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ProductModel }
     * 
     */
    public ProductModel createProductModel() {
        return new ProductModel();
    }

    /**
     * Create an instance of {@link AddNewProduct }
     * 
     */
    public AddNewProduct createAddNewProduct() {
        return new AddNewProduct();
    }

    /**
     * Create an instance of {@link SendPersonMessageResponse }
     * 
     */
    public SendPersonMessageResponse createSendPersonMessageResponse() {
        return new SendPersonMessageResponse();
    }

    /**
     * Create an instance of {@link AddProductResponse }
     * 
     */
    public AddProductResponse createAddProductResponse() {
        return new AddProductResponse();
    }

    /**
     * Create an instance of {@link ResponseStatus }
     * 
     */
    public ResponseStatus createResponseStatus() {
        return new ResponseStatus();
    }

    /**
     * Create an instance of {@link UpdateAndDeleteProduct }
     * 
     */
    public UpdateAndDeleteProduct createUpdateAndDeleteProduct() {
        return new UpdateAndDeleteProduct();
    }

    /**
     * Create an instance of {@link GetMessageAuthorResponse }
     * 
     */
    public GetMessageAuthorResponse createGetMessageAuthorResponse() {
        return new GetMessageAuthorResponse();
    }

    /**
     * Create an instance of {@link GetMessageAuthor }
     * 
     */
    public GetMessageAuthor createGetMessageAuthor() {
        return new GetMessageAuthor();
    }

    /**
     * Create an instance of {@link UpdateAndDeleteProductResponse }
     * 
     */
    public UpdateAndDeleteProductResponse createUpdateAndDeleteProductResponse() {
        return new UpdateAndDeleteProductResponse();
    }

    /**
     * Create an instance of {@link PrintMessage }
     * 
     */
    public PrintMessage createPrintMessage() {
        return new PrintMessage();
    }

    /**
     * Create an instance of {@link GetProductByProductCodeResponse }
     * 
     */
    public GetProductByProductCodeResponse createGetProductByProductCodeResponse() {
        return new GetProductByProductCodeResponse();
    }

    /**
     * Create an instance of {@link AddNewProductResponse }
     * 
     */
    public AddNewProductResponse createAddNewProductResponse() {
        return new AddNewProductResponse();
    }

    /**
     * Create an instance of {@link PrintMessageResponse }
     * 
     */
    public PrintMessageResponse createPrintMessageResponse() {
        return new PrintMessageResponse();
    }

    /**
     * Create an instance of {@link GetProductByProductCode }
     * 
     */
    public GetProductByProductCode createGetProductByProductCode() {
        return new GetProductByProductCode();
    }

    /**
     * Create an instance of {@link SendPersonMessage }
     * 
     */
    public SendPersonMessage createSendPersonMessage() {
        return new SendPersonMessage();
    }

    /**
     * Create an instance of {@link UpdateAndDeleteProductRequest }
     * 
     */
    public UpdateAndDeleteProductRequest createUpdateAndDeleteProductRequest() {
        return new UpdateAndDeleteProductRequest();
    }

    /**
     * Create an instance of {@link PersonData }
     * 
     */
    public PersonData createPersonData() {
        return new PersonData();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMessageAuthor }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "getMessageAuthor")
    public JAXBElement<GetMessageAuthor> createGetMessageAuthor(GetMessageAuthor value) {
        return new JAXBElement<GetMessageAuthor>(_GetMessageAuthor_QNAME, GetMessageAuthor.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProductByProductCode }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "getProductByProductCode")
    public JAXBElement<GetProductByProductCode> createGetProductByProductCode(GetProductByProductCode value) {
        return new JAXBElement<GetProductByProductCode>(_GetProductByProductCode_QNAME, GetProductByProductCode.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PrintMessageResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "printMessageResponse")
    public JAXBElement<PrintMessageResponse> createPrintMessageResponse(PrintMessageResponse value) {
        return new JAXBElement<PrintMessageResponse>(_PrintMessageResponse_QNAME, PrintMessageResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SendPersonMessage }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "sendPersonMessage")
    public JAXBElement<SendPersonMessage> createSendPersonMessage(SendPersonMessage value) {
        return new JAXBElement<SendPersonMessage>(_SendPersonMessage_QNAME, SendPersonMessage.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateAndDeleteProductResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "updateAndDeleteProductResponse")
    public JAXBElement<UpdateAndDeleteProductResponse> createUpdateAndDeleteProductResponse(UpdateAndDeleteProductResponse value) {
        return new JAXBElement<UpdateAndDeleteProductResponse>(_UpdateAndDeleteProductResponse_QNAME, UpdateAndDeleteProductResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PrintMessage }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "printMessage")
    public JAXBElement<PrintMessage> createPrintMessage(PrintMessage value) {
        return new JAXBElement<PrintMessage>(_PrintMessage_QNAME, PrintMessage.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNewProductResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "addNewProductResponse")
    public JAXBElement<AddNewProductResponse> createAddNewProductResponse(AddNewProductResponse value) {
        return new JAXBElement<AddNewProductResponse>(_AddNewProductResponse_QNAME, AddNewProductResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProductByProductCodeResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "getProductByProductCodeResponse")
    public JAXBElement<GetProductByProductCodeResponse> createGetProductByProductCodeResponse(GetProductByProductCodeResponse value) {
        return new JAXBElement<GetProductByProductCodeResponse>(_GetProductByProductCodeResponse_QNAME, GetProductByProductCodeResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SendPersonMessageResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "sendPersonMessageResponse")
    public JAXBElement<SendPersonMessageResponse> createSendPersonMessageResponse(SendPersonMessageResponse value) {
        return new JAXBElement<SendPersonMessageResponse>(_SendPersonMessageResponse_QNAME, SendPersonMessageResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProductModel }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "productModel")
    public JAXBElement<ProductModel> createProductModel(ProductModel value) {
        return new JAXBElement<ProductModel>(_ProductModel_QNAME, ProductModel.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNewProduct }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "addNewProduct")
    public JAXBElement<AddNewProduct> createAddNewProduct(AddNewProduct value) {
        return new JAXBElement<AddNewProduct>(_AddNewProduct_QNAME, AddNewProduct.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateAndDeleteProduct }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "updateAndDeleteProduct")
    public JAXBElement<UpdateAndDeleteProduct> createUpdateAndDeleteProduct(UpdateAndDeleteProduct value) {
        return new JAXBElement<UpdateAndDeleteProduct>(_UpdateAndDeleteProduct_QNAME, UpdateAndDeleteProduct.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ResponseStatus }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "responseStatus")
    public JAXBElement<ResponseStatus> createResponseStatus(ResponseStatus value) {
        return new JAXBElement<ResponseStatus>(_ResponseStatus_QNAME, ResponseStatus.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMessageAuthorResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "getMessageAuthorResponse")
    public JAXBElement<GetMessageAuthorResponse> createGetMessageAuthorResponse(GetMessageAuthorResponse value) {
        return new JAXBElement<GetMessageAuthorResponse>(_GetMessageAuthorResponse_QNAME, GetMessageAuthorResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddProductResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.ejb.com/", name = "addProductResponse")
    public JAXBElement<AddProductResponse> createAddProductResponse(AddProductResponse value) {
        return new JAXBElement<AddProductResponse>(_AddProductResponse_QNAME, AddProductResponse.class, null, value);
    }

}
