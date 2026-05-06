//ODA Generated JavaScript Stub for CommunityTransoutApplyVS.java.getTransInEventInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTransInEventInfoStub.js"></script>
function getTransInEventInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/communitytransoutapply/GetTransInEventInfoAction.do?method=getTransInEventInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

