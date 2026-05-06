//ODA Generated JavaScript Stub for PayForHrAndRslbVerifyVS.java.queryDetailDept
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryDetailDeptStub.js"></script>
function queryDetailDept(pfesdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforhrandrslbverify/QueryDetailDeptAction.do?method=queryDetailDept',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

