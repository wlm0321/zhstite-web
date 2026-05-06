//ODA Generated JavaScript Stub for OrgFundCancleVS.java.getOrgAd10Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgAd10InfoStub.js"></script>
function getOrgAd10Info(aaz001,aae140,start,end,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/orgfundcancle/GetOrgAd10InfoAction.do?method=getOrgAd10Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

