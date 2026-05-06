//ODA Generated JavaScript Stub for AddtoInsuredVS.java.selectAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectAab001Stub.js"></script>
function selectAab001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/foxaction/SelectAab001Action.do?method=selectAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

