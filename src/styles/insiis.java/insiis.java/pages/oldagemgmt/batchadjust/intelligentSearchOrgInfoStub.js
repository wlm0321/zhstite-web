//ODA Generated JavaScript Stub for BatchAdjustVS.java.intelligentSearchOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="intelligentSearchOrgInfoStub.js"></script>
function intelligentSearchOrgInfo(searchText,mode,start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  ODA_TRANSMIT_OBJECT.mode = mode;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/batchadjust/IntelligentSearchOrgInfoAction.do?method=intelligentSearchOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

