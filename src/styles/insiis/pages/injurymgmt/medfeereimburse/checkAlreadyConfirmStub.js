//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.checkAlreadyConfirm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
function checkAlreadyConfirm(ele003,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ele003 = ele003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/CheckAlreadyConfirmAction.do?method=checkAlreadyConfirm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

