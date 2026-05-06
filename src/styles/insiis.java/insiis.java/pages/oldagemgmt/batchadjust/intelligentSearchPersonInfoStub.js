//ODA Generated JavaScript Stub for BatchAdjustVS.java.intelligentSearchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="intelligentSearchPersonInfoStub.js"></script>
function intelligentSearchPersonInfo(eae003,searchText,start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/batchadjust/IntelligentSearchPersonInfoAction.do?method=intelligentSearchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

