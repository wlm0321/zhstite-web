//ODA Generated JavaScript Stub for QueryDemocraticReviewVS.java.takeHK25
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeHK25Stub.js"></script>
function takeHK25(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/querydemocraticreview/TakeHK25Action.do?method=takeHK25',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

