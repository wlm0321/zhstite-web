//ODA Generated JavaScript Stub for QueryDemocraticReviewVS.java.checkPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStub.js"></script>
function checkPerson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/querydemocraticreview/CheckPersonAction.do?method=checkPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

