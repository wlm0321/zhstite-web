//ODA Generated JavaScript Stub for BasicInfoQueryVS.java.getIf02s_2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIf02s_2Stub.js"></script>
function getIf02s_2(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/GetIf02s_2Action.do?method=getIf02s_2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

