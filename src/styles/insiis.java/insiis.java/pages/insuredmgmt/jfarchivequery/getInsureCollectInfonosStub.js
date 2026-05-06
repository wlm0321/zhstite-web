//ODA Generated JavaScript Stub for JFArchiveQueryVS.java.getInsureCollectInfonos
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureCollectInfonosStub.js"></script>
function getInsureCollectInfonos(aac001,aae140,aae003beg,aae003end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae003beg = aae003beg;
  ODA_TRANSMIT_OBJECT.aae003end = aae003end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jfarchivequery/GetInsureCollectInfonosAction.do?method=getInsureCollectInfonos',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

