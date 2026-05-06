//ODA Generated JavaScript Stub for JzgzdqVS.java.getJzgzdqInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJzgzdqInfoStub.js"></script>
function getJzgzdqInfo(aac001,aae016,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/jzgzdq/GetJzgzdqInfoAction.do?method=getJzgzdqInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

