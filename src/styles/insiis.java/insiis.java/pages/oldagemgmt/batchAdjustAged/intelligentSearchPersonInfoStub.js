//ODA Generated JavaScript Stub for BatchAdjustAgedVS.java.intelligentSearchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="intelligentSearchPersonInfoStub.js"></script>
function intelligentSearchPersonInfo(eae003,eae029,aae041,aae042,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.eae029 = eae029;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/batchAdjustAged/IntelligentSearchPersonInfoAction.do?method=intelligentSearchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

