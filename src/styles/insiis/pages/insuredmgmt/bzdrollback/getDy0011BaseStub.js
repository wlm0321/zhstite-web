//ODA Generated JavaScript Stub for RollbackBenefitVS.java.getDy0011Base
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDy0011BaseStub.js"></script>
function getDy0011Base(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/bzdrollback/GetDy0011BaseAction.do?method=getDy0011Base',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

