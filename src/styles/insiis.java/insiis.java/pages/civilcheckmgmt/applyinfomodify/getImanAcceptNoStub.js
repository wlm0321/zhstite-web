//ODA Generated JavaScript Stub for ApplyInfoModifyVS.java.getImanAcceptNo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImanAcceptNoStub.js"></script>
function getImanAcceptNo(businessType,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.businessType = businessType;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/applyinfomodify/GetImanAcceptNoAction.do?method=getImanAcceptNo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

