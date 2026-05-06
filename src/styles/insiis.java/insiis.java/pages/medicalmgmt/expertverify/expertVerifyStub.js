//ODA Generated JavaScript Stub for ExpertVerifyVS.java.expertVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="expertVerifyStub.js"></script>
function expertVerify(aeqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aeqDTO = aeqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expertverify/ExpertVerifyAction.do?method=expertVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

