//ODA Generated JavaScript Stub for EndYearsChangeVS.java.doCount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doCountStub.js"></script>
function doCount(aac001,eac061,eae007,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/endyearschange/DoCountAction.do?method=doCount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

