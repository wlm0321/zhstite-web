//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.select
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectStub.js"></script>
function select(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/SelectAction.do?method=select',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

