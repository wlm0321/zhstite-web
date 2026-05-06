//ODA Generated JavaScript Stub for InductrialQueryVS.java.takeac01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeac01Stub.js"></script>
function takeac01(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/inductrialquery/Takeac01Action.do?method=takeac01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

