//ODA Generated JavaScript Stub for ReiExpVS.java.getAaz267KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz267KeyAndValueStub.js"></script>
function getAaz267KeyAndValue(oiDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.oiDTO = oiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetAaz267KeyAndValueAction.do?method=getAaz267KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

