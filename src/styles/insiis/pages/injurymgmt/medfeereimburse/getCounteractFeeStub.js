//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getCounteractFee
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCounteractFeeStub.js"></script>
function getCounteractFee(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetCounteractFeeAction.do?method=getCounteractFee',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

