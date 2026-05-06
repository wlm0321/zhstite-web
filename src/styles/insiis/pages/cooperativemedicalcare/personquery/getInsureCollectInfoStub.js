//ODA Generated JavaScript Stub for PersonQueryVS.java.getInsureCollectInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
function getInsureCollectInfo(aac001,aae140,aae003beg,aae003end,aae078,aac008,aae017,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae003beg = aae003beg;
  ODA_TRANSMIT_OBJECT.aae003end = aae003end;
  ODA_TRANSMIT_OBJECT.aae078 = aae078;
  ODA_TRANSMIT_OBJECT.aac008 = aac008;
  ODA_TRANSMIT_OBJECT.aae017 = aae017;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/personquery/GetInsureCollectInfoAction.do?method=getInsureCollectInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

