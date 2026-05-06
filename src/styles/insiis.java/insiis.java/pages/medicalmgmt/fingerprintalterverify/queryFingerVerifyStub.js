//ODA Generated JavaScript Stub for FingerprintAlterVerifyVS.java.queryFingerVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFingerVerifyStub.js"></script>
function queryFingerVerify(qfDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qfDTO = qfDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/fingerprintalterverify/QueryFingerVerifyAction.do?method=queryFingerVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

