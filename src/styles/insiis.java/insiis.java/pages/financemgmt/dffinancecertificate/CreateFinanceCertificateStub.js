//ODA Generated JavaScript Stub for DfFinanceCertificateVS.java.CreateFinanceCertificate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="CreateFinanceCertificateStub.js"></script>
function CreateFinanceCertificate(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/dffinancecertificate/CreateFinanceCertificateAction.do?method=CreateFinanceCertificate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

