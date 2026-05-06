//ODA Generated JavaScript Stub for BasicInfoQueryVS.java.getIf02s
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIf02sStub.js"></script>
function getIf02s(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/GetIf02sAction.do?method=getIf02s',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

