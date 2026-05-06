//ODA Generated JavaScript Stub for FillmedYearApply2020VS.java.getInsur
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsurStub.js"></script>
function getInsur(aac001,aaz001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear2020/GetInsurAction.do?method=getInsur',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

