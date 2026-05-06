//ODA Generated JavaScript Stub for RelativeNursingVS.java.checkSame
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkSameStub.js"></script>
function checkSame(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursing/CheckSameAction.do?method=checkSame',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

