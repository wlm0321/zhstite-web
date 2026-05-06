//ODA Generated JavaScript Stub for AlertRetireVS.java.findPersonInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
function findPersonInsureInfo(aac001,aaz001,time,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.time = time;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/FindPersonInsureInfoAction.do?method=findPersonInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

