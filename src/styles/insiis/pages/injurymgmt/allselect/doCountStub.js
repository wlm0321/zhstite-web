//ODA Generated JavaScript Stub for AllInjurySelectVS.java.doCount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doCountStub.js"></script>
function doCount(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allselect/DoCountAction.do?method=doCount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

