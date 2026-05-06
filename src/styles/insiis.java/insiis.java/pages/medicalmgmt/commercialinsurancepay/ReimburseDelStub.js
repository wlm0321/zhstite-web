//ODA Generated JavaScript Stub for ComInsPayVS.java.ReimburseDel
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="ReimburseDelStub.js"></script>
function ReimburseDel(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsurancepay/ReimburseDelAction.do?method=ReimburseDel',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

