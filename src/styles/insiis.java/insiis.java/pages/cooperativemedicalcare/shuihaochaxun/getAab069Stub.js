//ODA Generated JavaScript Stub for shuihaochaxunVS.java.getAab069
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab069Stub.js"></script>
function getAab069(aab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/shuihaochaxun/GetAab069Action.do?method=getAab069',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

