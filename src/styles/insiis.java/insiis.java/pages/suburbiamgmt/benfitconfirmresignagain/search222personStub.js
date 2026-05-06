//ODA Generated JavaScript Stub for BenfitconfirmResignAgainVS.java.search222person
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="search222personStub.js"></script>
function search222person(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/benfitconfirmresignagain/Search222personAction.do?method=search222person',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

