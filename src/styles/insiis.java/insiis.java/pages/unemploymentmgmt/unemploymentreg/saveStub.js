//ODA Generated JavaScript Stub for UnemploymentRegVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(uedto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.uedto = uedto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

