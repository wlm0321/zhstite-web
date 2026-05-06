//ODA Generated JavaScript Stub for BillReferVS.java.orgRefer
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="orgReferStub.js"></script>
function orgRefer(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/OrgReferAction.do?method=orgRefer',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

