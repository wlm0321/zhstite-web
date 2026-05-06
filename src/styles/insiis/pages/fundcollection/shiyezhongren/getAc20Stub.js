//ODA Generated JavaScript Stub for ShiYeZhongRen.java.getAc20
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAc20Stub.js"></script>
function getAc20(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/shiyezhongren/GetAc20Action.do?method=getAc20',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

