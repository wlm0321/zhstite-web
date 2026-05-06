//ODA Generated JavaScript Stub for AddRegVS.java.aae140check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="aae140checkStub.js"></script>
function aae140check(aaz001,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  alert(111);
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/Aae140checkAction.do?method=aae140check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

