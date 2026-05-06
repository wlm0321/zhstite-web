//ODA Generated JavaScript Stub for ReiExpVS.java.queryQualification
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryQualificationStub.js"></script>
function queryQualification(mrriDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mrriDTO = mrriDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/QueryQualificationAction.do?method=queryQualification',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

