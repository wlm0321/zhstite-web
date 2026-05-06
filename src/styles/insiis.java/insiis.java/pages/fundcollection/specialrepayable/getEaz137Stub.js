//ODA Generated JavaScript Stub for SpecialrepayableVS.java.getEaz137
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaz137Stub.js"></script>
function getEaz137(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/specialrepayable/GetEaz137Action.do?method=getEaz137',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

