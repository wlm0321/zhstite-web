//ODA Generated JavaScript Stub for LocateMonthlyVS.java.getmonthdata
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getmonthdataStub.js"></script>
function getmonthdata(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/allocatemonthly/GetmonthdataAction.do?method=getmonthdata',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

