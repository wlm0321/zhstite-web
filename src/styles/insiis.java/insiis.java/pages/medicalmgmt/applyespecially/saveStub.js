//ODA Generated JavaScript Stub for ApplyEspeciallyVerifyVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(aaz107,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/applyespeciallyverify/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

