//ODA Generated JavaScript Stub for BenfitconfirmResignAgainVS.java.searchperson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchpersonStub.js"></script>
function searchperson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/benfitconfirmresignagain/SearchpersonAction.do?method=searchperson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

