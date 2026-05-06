//ODA Generated JavaScript Stub for PayForEspOutptVerifyVS.java.queryEspVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryEspVerifyStub.js"></script>
function queryEspVerify(pfeoDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfeoDTO = pfeoDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespoutptverify/QueryEspVerifyAction.do?method=queryEspVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

