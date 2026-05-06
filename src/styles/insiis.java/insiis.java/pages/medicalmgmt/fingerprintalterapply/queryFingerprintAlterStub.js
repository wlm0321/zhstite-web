//ODA Generated JavaScript Stub for FingerprintAlterApplyVS.java.queryFingerprintAlter
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFingerprintAlterStub.js"></script>
function queryFingerprintAlter(qfDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qfDTO = qfDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/fingerprintalterapply/QueryFingerprintAlterAction.do?method=queryFingerprintAlter',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

