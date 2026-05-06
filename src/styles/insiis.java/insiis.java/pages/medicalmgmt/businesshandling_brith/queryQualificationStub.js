//ODA Generated JavaScript Stub for BusinessHandling_brithVS.java.queryQualification
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryQualificationStub.js"></script>
function queryQualification(mrriDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mrriDTO = mrriDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/businesshandling_brith/QueryQualificationAction.do?method=queryQualification',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

