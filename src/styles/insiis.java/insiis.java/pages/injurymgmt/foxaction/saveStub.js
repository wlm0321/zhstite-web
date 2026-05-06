//ODA Generated JavaScript Stub for AddtoInsuredVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(eac001,aab001,biaoji,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.biaoji = biaoji;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/foxaction/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

