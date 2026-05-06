//ODA Generated JavaScript Stub for FillmedYearApply2020VS.java.checkContinue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkContinueStub.js"></script>
function checkContinue(aac001,aae003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae003 = aae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear2020/CheckContinueAction.do?method=checkContinue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

