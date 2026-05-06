//ODA Generated JavaScript Stub for BlackListParaMaintainVS.java.getBlackListInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBlackListInfoStub.js"></script>
function getBlackListInfo(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/blacklistparamaintain/GetBlackListInfoAction.do?method=getBlackListInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

