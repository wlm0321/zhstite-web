//ODA Generated JavaScript Stub for TransinWarrantRegVS.java.getPersonTransinWarrantInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonTransinWarrantInfoStub.js"></script>
function getPersonTransinWarrantInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/transinwarrantreg/GetPersonTransinWarrantInfoAction.do?method=getPersonTransinWarrantInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

