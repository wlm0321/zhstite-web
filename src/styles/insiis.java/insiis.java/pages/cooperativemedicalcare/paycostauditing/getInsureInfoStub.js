//ODA Generated JavaScript Stub for PayCostAuditingVS.java.getInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureInfoStub.js"></script>
function getInsureInfo(aaz001,eac132,aae135,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac132 = eac132;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/paycostauditing/GetInsureInfoAction.do?method=getInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

