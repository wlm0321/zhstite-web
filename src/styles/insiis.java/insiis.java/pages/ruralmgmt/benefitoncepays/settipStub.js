//ODA Generated JavaScript Stub for BenefitOncePaysVS.java.settip
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="settipStub.js"></script>
function settip(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/benefitoncepays/SettipAction.do?method=settip',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

