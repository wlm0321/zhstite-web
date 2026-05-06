//ODA Generated JavaScript Stub for JBtransferVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(form,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.form = form;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jbtransfer/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

