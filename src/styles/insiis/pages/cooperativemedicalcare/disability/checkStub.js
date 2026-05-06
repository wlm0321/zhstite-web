//ODA Generated JavaScript Stub for DisbilityCancellationVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(aae135,ald001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.ald001 = ald001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

