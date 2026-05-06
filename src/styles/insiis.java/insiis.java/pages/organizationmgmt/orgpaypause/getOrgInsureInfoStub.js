//ODA Generated JavaScript Stub for OrgPayPauseRestorVS.java.getOrgInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInsureInfoStub.js"></script>
function getOrgInsureInfo(aaz001,aab051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aab051 = aab051;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orgpaypause/GetOrgInsureInfoAction.do?method=getOrgInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

