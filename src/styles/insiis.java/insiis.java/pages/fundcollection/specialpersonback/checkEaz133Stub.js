//ODA Generated JavaScript Stub for SpecialPersonBackVS.java.checkEaz133
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEaz133Stub.js"></script>
function checkEaz133(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/specialpersonback/CheckEaz133Action.do?method=checkEaz133',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

